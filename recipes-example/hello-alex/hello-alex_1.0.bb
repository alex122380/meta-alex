SUMMARY = "A simple hello world C++ program"
DESCRIPTION = "My first custom C++ Yocto recipe"
LICENSE = "CLOSED"

SRC_URI = "file://hello-alex.cpp"

S = "${WORKDIR}"

do_compile() {
    ${CXX} ${CXXFLAGS} ${LDFLAGS} hello-alex.cpp -o hello-alex
}

do_install() {
    install -d ${D}${bindir}
    install -m 0755 hello-alex ${D}${bindir}/hello-alex
}
