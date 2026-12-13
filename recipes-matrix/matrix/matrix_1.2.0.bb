SUMMARY = "Matrix System: task-based management application"
DESCRIPTION = "A single-process application where each task is a pthread \
with its own mailbox. Ported from an RTOS firmware to Linux user space."
HOMEPAGE = "https://github.com/alex122380/MatrixLinux"

# No license file in the project yet. CLOSED skips the license checksum
# check; replace it once the project has a LICENSE file.
LICENSE = "CLOSED"

# cmake:     configure/compile/install with CMake and the cross toolchain
# pkgconfig: lets CMake find libgpiod for the target, not for the host
inherit cmake pkgconfig

# Build-time dependency: libgpiod headers and library (from meta-oe)
DEPENDS = "libgpiod"

# Target build: use libgpiod for GPIO, and skip the host unit tests
EXTRA_OECMAKE = "-DMATRIX_USE_OPENEMBEDDED=ON -DMATRIX_BUILD_TESTS=OFF"

# The source location is not set here on purpose: local.conf points this
# recipe at a local working copy with externalsrc.