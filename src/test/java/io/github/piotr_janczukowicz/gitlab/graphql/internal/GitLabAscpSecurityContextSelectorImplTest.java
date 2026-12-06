package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpScanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityBoundary;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAscpSecurityGuidelineSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAscpSecurityContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"authenticationModel\":\"x\"" + "," + "\"authorizationModel\":\"x\""
            + "," + "\"dataSensitivity\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"scan\":{\"baseCommitSha\": \"x\"}"
            + "," + "\"securityBoundary\":[\"NETWORK_ACCESS\"]" + ","
            + "\"securityGuidelines\":{\"nodes\": [{\"businessContext\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"summary\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAscpSecurityContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.authenticationModel());
        values.add(selector.authorizationModel());
        values.add(selector.dataSensitivity());
        values.add(selector.id());
        values.add(selector.scan(GitLabAscpScanSelector::baseCommitSha));
        values.add(selector.securityBoundary());
        values.add(selector.securityGuidelines(Paging.first(1), GitLabAscpSecurityGuidelineSelector::businessContext));
        values.add(selector.summary());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAscpSecurityContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAscpSecurityContextSelectorImpl::new,
                GitLabAscpSecurityContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of(GitLabAscpSecurityBoundary.NETWORK_ACCESS),
                        new Connection<>(List.of("x"), false, null),
                        "x");
    }
}
