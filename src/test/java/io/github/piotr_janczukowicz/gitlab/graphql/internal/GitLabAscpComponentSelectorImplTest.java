package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpComponentSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityContextSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpComponentSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"dependencies\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"description\":\"x\"" + "," + "\"expectedUserBehavior\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"scan\":{\"baseCommitSha\": \"x\"}" + "," + "\"securityContext\":{\"authenticationModel\": \"x\"}" + ","
            + "\"subDirectory\":\"x\"" + "," + "\"title\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabAscpComponentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.dependencies(Paging.first(1), GitLabAscpComponentSelector::createdAt));
        values.add(selector.description());
        values.add(selector.expectedUserBehavior());
        values.add(selector.id());
        values.add(selector.scan(GitLabAscpScanSelector::baseCommitSha));
        values.add(selector.securityContext(GitLabAscpSecurityContextSelector::authenticationModel));
        values.add(selector.subDirectory());
        values.add(selector.title());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAscpComponentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAscpComponentSelectorImpl::new, GitLabAscpComponentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }
}
