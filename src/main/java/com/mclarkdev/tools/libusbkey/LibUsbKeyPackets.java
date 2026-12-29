package com.mclarkdev.tools.libusbkey;

/**
 * LibUsbKey // LibUsbKeyPackets
 * 
 * @author Matthew R. Clark (MClarkDev.com, 2021-2026)
 */
public class LibUsbKeyPackets {

	/**
	 * Shared 16-byte info packet with command byte {@code 0x01} and 15 zero bytes.
	 * Copy the array before modifying it.
	 */
	public static final byte[] _PKY_INFO = new byte[] { //
			0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, //
			0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 };

	/**
	 * Shared 16-byte heartbeat packet with command byte {@code 0x02} and 15 zero bytes.
	 * Copy the array before modifying it.
	 */
	public static final byte[] _PKY_HEARTBEAT = new byte[] { //
			0x02, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, //
			0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 };
}
