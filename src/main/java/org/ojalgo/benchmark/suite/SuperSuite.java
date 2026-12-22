package org.ojalgo.benchmark.suite;

import org.ojalgo.benchmark.BenchmarkSuite;
import org.ojalgo.benchmark.MatrixBenchmarkOperation;
import org.openjdk.jmh.runner.RunnerException;

/**
 * All the benchmarks – those of every other suite, as well as those that don't belong to any other suite.
 * <p>
 * {@link MatrixBenchmarkOperation} implements this interface, so every benchmark inherits it. Benchmarks
 * should not declare it themselves, and new ones are included automatically.
 *
 * @author apete
 */
public interface SuperSuite extends BenchmarkSuite {

    static void main(final String[] args) throws RunnerException {
        BenchmarkSuite.run(SuperSuite.class);
    }

}
