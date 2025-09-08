package org.example;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
@Fork(1)
@Warmup(iterations = 1, time = 100, timeUnit = TimeUnit.MILLISECONDS)
@Measurement(iterations = 1, time = 100, timeUnit = TimeUnit.MILLISECONDS)
public class UnoptimizedBenchmark {
    @Param({"2","6","10"}) public int base;
    @Param({"4","16"})     public int exp;

    @Benchmark
    public void run(Blackhole bh) { bh.consume(Main.unoptimizedDCPower(base, exp)); }
}