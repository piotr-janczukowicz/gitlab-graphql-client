package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPolicyApproversTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allGroups\":[{\"avatarUrl\": \"x\"}]" + ","
            + "\"customRoles\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "," + "\"roles\":[\"GUEST\"]" + ","
            + "\"users\":[{\"active\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabPolicyApproversTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allGroups(GitLabPolicyApprovalGroupSelector::avatarUrl));
        values.add(selector.customRoles(GitLabMemberRoleSelector::createdAt));
        values.add(selector.roles());
        values.add(selector.users(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPolicyApproversTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPolicyApproversTypeSelectorImpl::new,
                GitLabPolicyApproversTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        List.of(GitLabMemberAccessLevelName.GUEST),
                        List.of(true));
    }
}
