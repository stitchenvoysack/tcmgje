// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
/*
 * SPDX-License-Identifier: MIT
 */
package org.ta4j.core.criteria.pnl;

import org.ta4j.core.criteria.NumberOfWinningPositionsCriterion;

/**
 * Average net profit criterion.
 */
public class NetAverageProfitCriterion extends AbstractAveragePnlCriterion {

    public NetAverageProfitCriterion() {
        super(new NetProfitCriterion(), new NumberOfWinningPositionsCriterion());
    }

}
