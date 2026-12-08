// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
/*
 * SPDX-License-Identifier: MIT
 */
package org.ta4j.core.reports;

import org.ta4j.core.num.Num;

import java.util.Objects;

public interface PerformanceReport extends Comparable<PerformanceReport> {

    public Num getPerformanceMetric();

    default int compareTo(PerformanceReport o) {
        Objects.requireNonNull(o, "Cannot compare PerformanceReport instance to null");

        return this.getPerformanceMetric().compareTo(o.getPerformanceMetric());
    }
}
