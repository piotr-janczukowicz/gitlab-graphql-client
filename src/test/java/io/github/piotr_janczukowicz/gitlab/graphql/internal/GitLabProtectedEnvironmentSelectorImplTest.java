package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProtectedEnvironmentSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"approvalRules\":{\"nodes\": [{\"requiredApprovals\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"deployAccessLevels\":{\"nodes\": [{\"accessLevel\": {\"humanAccess\": \"x\"}}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"name\":\"x\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"requiredApprovalCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabProtectedEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.approvalRules(
                Paging.first(1), GitLabProtectedEnvironmentApprovalRuleSelector::requiredApprovals));
        values.add(selector.deployAccessLevels(
                Paging.first(1), child -> child.accessLevel(GitLabAccessLevelSelector::humanAccess)));
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.name());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.requiredApprovalCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProtectedEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProtectedEnvironmentSelectorImpl::new,
                GitLabProtectedEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        "x",
                        1.5,
                        1);
    }
}
