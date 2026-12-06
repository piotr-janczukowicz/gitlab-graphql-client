package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApproversTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabApprovalPolicyAttributesTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actionApprovers\":[{\"roles\": [\"GUEST\"]}]" + ","
            + "\"allGroupApprovers\":[{\"avatarUrl\": \"x\"}]" + ","
            + "\"customRoles\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "," + "\"deprecatedProperties\":[\"x\"]"
            + "," + "\"enforcementType\":\"ENFORCE\"" + "," + "\"roleApprovers\":[\"GUEST\"]" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
            + "\"userApprovers\":[{\"active\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabApprovalPolicyAttributesTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actionApprovers(GitLabPolicyApproversTypeSelector::roles));
        values.add(selector.allGroupApprovers(GitLabPolicyApprovalGroupSelector::avatarUrl));
        values.add(selector.customRoles(GitLabMemberRoleSelector::createdAt));
        values.add(selector.deprecatedProperties());
        values.add(selector.enforcementType());
        values.add(selector.roleApprovers());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.userApprovers(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabApprovalPolicyAttributesTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabApprovalPolicyAttributesTypeSelectorImpl::new,
                GitLabApprovalPolicyAttributesTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(List.of(GitLabMemberAccessLevelName.GUEST)),
                        List.of("x"),
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        List.of("x"),
                        GitLabPolicyEnforcementType.ENFORCE,
                        List.of(GitLabMemberAccessLevelName.GUEST),
                        true,
                        List.of(true));
    }
}
