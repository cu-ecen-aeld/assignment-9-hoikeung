# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
#
# The following license files were not able to be identified and are
# represented as "Unknown" below, you will need to check them yourself:
#   LICENSE
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0-only;md5=801f80980d171dd6425610833a22dbe6"

inherit module update-rc.d

INITSCRIPT_NAME = "aesd-char-driver-init"

SRC_URI = "git://git@github.com/cu-ecen-aeld/assignments-3-and-later-hoikeung.git;protocol=ssh;branch=main"
SRC_URI += " file://aesd-char-driver-init"

# Modify these as desired
PV = "1.0+git${SRCPV}"
SRCREV = "b64651ad60531fb23f40dd752c2424b9cdc88c22"

S = "${WORKDIR}/git"

MODULES_MODULE_SYMVERS_LOCATION = "aesd-char-driver"

EXTRA_OEMAKE += " -C ${STAGING_KERNEL_DIR} M=${S}/aesd-char-driver EXTRA_CFLAGS="-std=gnu99 -Wno-declaration-after-statement -include linux/slab.h""

do_install () {
	install -d ${D}${sysconfdir}/init.d
	install -d ${D}/lib/modules/${KERNEL_VERSION}/extra
	install -m 0644 ${S}/aesd-char-driver/*.ko ${D}/lib/modules/${KERNEL_VERSION}/extra
	install -m 0755 ${WORKDIR}/aesd-char-driver-init ${D}${sysconfdir}/init.d/aesd-char-driver-init
}

FILES:${PN} += "${sysconfdir}/init.d/aesd-char-driver-init"

