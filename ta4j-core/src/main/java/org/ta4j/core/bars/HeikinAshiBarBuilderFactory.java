// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
/*
 * SPDX-License-Identifier: MIT
 */
package org.ta4j.core.bars;

import org.ta4j.core.BarBuilder;
import org.ta4j.core.BarBuilderFactory;
import org.ta4j.core.BarSeries;

public class HeikinAshiBarBuilderFactory implements BarBuilderFactory {

    @Override
    public BarBuilder createBarBuilder(BarSeries series) {
        return new HeikinAshiBarBuilder(series.numFactory()).bindTo(series);
    }

}
