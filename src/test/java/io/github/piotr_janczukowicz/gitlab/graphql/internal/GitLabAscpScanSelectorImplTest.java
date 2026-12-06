package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpScanSelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseCommitSha\":\"x\"" + ","
            + "\"baseScan\":{\"baseCommitSha\": \"x\"}" + "," + "\"commitSha\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"scanSequence\":1" + ","
            + "\"scanType\":\"FULL\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAscpScanSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseCommitSha());
        values.add(selector.baseScan(GitLabAscpScanSelector::baseCommitSha));
        values.add(selector.commitSha());
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.scanSequence());
        values.add(selector.scanType());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAscpScanSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAscpScanSelectorImpl::new, GitLabAscpScanSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        1,
                        GitLabAscpScanType.FULL,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
