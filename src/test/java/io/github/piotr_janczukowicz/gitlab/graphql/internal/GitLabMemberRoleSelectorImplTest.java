package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableStandardPermissionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMemberRoleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseAccessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"dependentSecurityPolicies\":[{\"csp\": true}]" + ","
            + "\"description\":\"x\"" + "," + "\"detailsPath\":\"x\"" + "," + "\"editPath\":\"x\"" + ","
            + "\"enabledPermissions\":{\"nodes\": [{\"availableFor\": [\"x\"]}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + "," + "\"membersCount\":1" + "," + "\"name\":\"x\"" + "," + "\"usersCount\":1"
            + "}";

    private static List<Object> readWithArguments(final GitLabMemberRoleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseAccessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.createdAt());
        values.add(selector.dependentSecurityPolicies(GitLabApprovalPolicySelector::csp));
        values.add(selector.description());
        values.add(selector.detailsPath());
        values.add(selector.editPath());
        values.add(selector.enabledPermissions(
                Paging.first(1), GitLabCustomizableStandardPermissionSelector::availableFor));
        values.add(selector.id());
        values.add(selector.membersCount());
        values.add(selector.name());
        values.add(selector.usersCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMemberRoleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabMemberRoleSelectorImpl::new, GitLabMemberRoleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of(true),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(List.of("x")), false, null),
                        "x",
                        1,
                        "x",
                        1);
    }
}
