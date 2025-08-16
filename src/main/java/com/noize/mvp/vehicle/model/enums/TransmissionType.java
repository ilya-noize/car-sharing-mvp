package com.noize.mvp.vehicle.model.enums;

/**
 * Here are common transmission types:
 * <ul>
 *     <li><b>Manual Transmission (MT)</b>: Requires the driver to manually shift gears using a clutch pedal and a gear stick.</li>
 *     <li><b>Automatic Transmission (AT)</b>: Automatically changes gear ratios as the vehicle moves, freeing the driver from manually shifting gears.</li>
 *     <li><b>Continuously Variable Transmission (CVT)</b>: Does not use fixed gears but rather a continuous range of effective gear ratios, providing smooth acceleration.</li>
 *     <li><b>Automated Manual Transmission (AMT) / Semi-Automatic</b>: Essentially a manual transmission with an automated clutch and gear shifting system, allowing for automatic or manual (paddle shifters) operation without a clutch pedal.</li>
 *     <li><b>Dual-Clutch Transmission (DCT)</b>: A type of automatic transmission that uses two separate clutches for odd and even gear sets, allowing for very fast and smooth gear changes.</li>
 *     <li><b>Tiptronic (or similar branded names)</b>: A type of automatic transmission that allows the driver to manually select gears using paddle shifters or a gear lever, while still retaining the option for full automatic operation.</li>
 * </ul>
 */
public enum TransmissionType {
    MT,
    AT,
    CVT,
    AMT,
    DCT,
    TIPTRONIC
}
