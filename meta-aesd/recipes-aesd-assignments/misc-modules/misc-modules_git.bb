# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=f098732a73b5f6f3430472f5b094ffdb"

inherit module update-rc.d

INITSCRIPT_NAME = "misc-modules-init"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignment-7-hoikeung.git;protocol=ssh;branch=main"
SRC_URI += " file://misc-modules-init"

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "7e054a1bb67203ec70edf920460e7e63c1e660a0"

S = "${WORKDIR}/git"

MODULES_MODULE_SYMVERS_LOCATION = "misc-modules"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/misc-modules EXTRA_CFLAGS=-I${S}/include"

do_install () {
	module_do_install
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${WORKDIR}/misc-modules-init ${D}${sysconfdir}/init.d/misc-modules-init
}

FILES:${PN} += "${sysconfdir}/init.d/misc-modules-init"

RPROVIDES:${PN} += "kernel-module-misc-modules"

