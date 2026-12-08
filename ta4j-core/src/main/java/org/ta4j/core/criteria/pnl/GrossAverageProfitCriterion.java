// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
/*
 * SPDX-License-Identifier: MIT
 */
package org.ta4j.core.criteria.pnl;

import org.ta4j.core.criteria.NumberOfWinningPositionsCriterion;

/**
 * Average gross profit criterion.
 */
public class GrossAverageProfitCriterion extends AbstractAveragePnlCriterion {

    public GrossAverageProfitCriterion() {
        super(new GrossProfitCriterion(), new NumberOfWinningPositionsCriterion());
    }

}
