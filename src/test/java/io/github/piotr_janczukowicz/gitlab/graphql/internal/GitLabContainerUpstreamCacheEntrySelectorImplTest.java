package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerUpstreamCacheEntrySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"contentType\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"downloadedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"downloadsCount\":1" + "," + "\"fileMd5\":\"x\"" + "," + "\"fileSha1\":\"x\"" + "," + "\"id\":\"x\""
            + "," + "\"relativePath\":\"x\"" + "," + "\"size\":\"1\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"upstreamCheckedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"upstreamEtag\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerUpstreamCacheEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.contentType());
        values.add(selector.createdAt());
        values.add(selector.downloadedAt());
        values.add(selector.downloadsCount());
        values.add(selector.fileMd5());
        values.add(selector.fileSha1());
        values.add(selector.id());
        values.add(selector.relativePath());
        values.add(selector.size());
        values.add(selector.updatedAt());
        values.add(selector.upstreamCheckedAt());
        values.add(selector.upstreamEtag());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerUpstreamCacheEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerUpstreamCacheEntrySelectorImpl::new,
                GitLabContainerUpstreamCacheEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        BigInteger.ONE,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x");
    }
}
