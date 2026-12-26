SUMMARY = "matrix-c: actor-based management application"
DESCRIPTION = "A rewrite of the MatrixLinux management application: actors \
(threads with mailboxes) that talk only by messages."
HOMEPAGE = "https://github.com/alex122380/matrix-c"

# No license file in the project yet. CLOSED skips the license checksum
# check; replace it once the project has a LICENSE file.
LICENSE = "CLOSED"

# cmake:     configure/compile/install with CMake and the cross toolchain
inherit cmake

# The source location is not set here on purpose: local.conf points this
# recipe at a local working copy with externalsrc.
