// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
/*
 * SPDX-License-Identifier: MIT
 */
package org.ta4j.core.indicators.macd;

import org.ta4j.core.num.Num;

/**
 * Bundle of MACD line values for a single index.
 *
 * @param macd      MACD value
 * @param signal    signal-line value
 * @param histogram histogram value
 * @since 0.22.3
 */
public record MACDLineValues(Num macd, Num signal, Num histogram) {
}
