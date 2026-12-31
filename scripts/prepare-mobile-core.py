"""Apply the mobile changes to the pinned upstream submodule without changing its index."""
from pathlib import Path
import subprocess

root = Path(__file__).resolve().parents[1]
core = root / "core"
patch = Path(__file__).with_name("mobile-core.patch").resolve()


def git(*args):
    return subprocess.check_output(["git", "-C", core, *args]).decode().strip()


if not (core / ".git").exists():
    raise SystemExit("Initialize the core submodule first.")
pin = subprocess.check_output(["git", "-C", root, "rev-parse", ":core"]).decode().strip()
if git("rev-parse", "HEAD") != pin:
    raise SystemExit("The core revision differs from the parent repository's pin.")

# Remove only tracked, unmodified files from the retired source sets.
retired = []
for name in git("ls-files", "-z").strip("\\0").split("\\0"):
    if (name.startswith(("media/media-jvm/", "media/media-jvm-ui/"))
            or "/src/jvmMain/" in name or "/src/jvmTest/" in name
            or name.endswith("/BrowserLoginRepository.kt")):
        if (core / name).exists():
            retired.append(name)
if retired and git("diff", "--name-only", "HEAD", "--", *retired):
    raise SystemExit("Local edits in retired core files. Preserve them before preparing core.")

if subprocess.run(["git", "-C", core, "apply", "--reverse", "--check", patch],
                  stderr=subprocess.DEVNULL).returncode:
    git("apply", "--whitespace=nowarn", str(patch))
for name in retired:
    (core / name).unlink()
