package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenScopePolicies;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiJobTokenScopeAllowlistEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"addedBy\":{\"active\": true}" + "," + "\"autopopulated\":true" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"defaultPermissions\":true" + ","
            + "\"direction\":\"x\"" + "," + "\"jobTokenPolicies\":[\"READ_BADGES\"]" + ","
            + "\"sourceProject\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"target\":{\"__typename\": \"CiJobTokenAccessibleGroup\", \"avatarUrl\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTokenScopeAllowlistEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addedBy(GitLabUserCoreSelector::active));
        values.add(selector.autopopulated());
        values.add(selector.createdAt());
        values.add(selector.defaultPermissions());
        values.add(selector.direction());
        values.add(selector.jobTokenPolicies());
        values.add(selector.sourceProject(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.target(child -> child.on(
                GitLabCiJobTokenAccessibleGroupSelector.class, GitLabCiJobTokenAccessibleGroupSelector::avatarUrl)));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenScopeAllowlistEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenScopeAllowlistEntrySelectorImpl::new,
                GitLabCiJobTokenScopeAllowlistEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        "x",
                        List.of(GitLabCiJobTokenScopePolicies.READ_BADGES),
                        1.5,
                        "x");
    }
}
