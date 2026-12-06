package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApproversTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanResultPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"actionApprovers\":[{\"roles\": [\"GUEST\"]}]" + ","
            + "\"allGroupApprovers\":[{\"avatarUrl\": \"x\"}]" + "," + "\"csp\":true" + ","
            + "\"customRoles\":[{\"createdAt\": \"2024-05-01T10:15:30Z\"}]" + "," + "\"deprecatedProperties\":[\"x\"]"
            + "," + "\"description\":\"x\"" + "," + "\"editPath\":\"x\"" + "," + "\"enabled\":true" + ","
            + "\"enforcementType\":\"ENFORCE\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"policyConfigurationId\":\"x\"" + "," + "\"policyScope\":{\"excludingArchivedProjects\": true}" + ","
            + "\"roleApprovers\":[\"GUEST\"]" + ","
            + "\"source\":{\"__typename\": \"GroupSecurityPolicySource\", \"inherited\": true}" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"userApprovers\":[{\"active\": true}]" + ","
            + "\"yaml\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabScanResultPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actionApprovers(GitLabPolicyApproversTypeSelector::roles));
        values.add(selector.allGroupApprovers(GitLabPolicyApprovalGroupSelector::avatarUrl));
        values.add(selector.csp());
        values.add(selector.customRoles(GitLabMemberRoleSelector::createdAt));
        values.add(selector.deprecatedProperties());
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.enabled());
        values.add(selector.enforcementType());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.policyConfigurationId());
        values.add(selector.policyScope(GitLabPolicyScopeSelector::excludingArchivedProjects));
        values.add(selector.roleApprovers());
        values.add(selector.source(child -> child.on(
                GitLabGroupSecurityPolicySourceSelector.class, GitLabGroupSecurityPolicySourceSelector::inherited)));
        values.add(selector.updatedAt());
        values.add(selector.userApprovers(GitLabUserCoreSelector::active));
        values.add(selector.yaml());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanResultPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanResultPolicySelectorImpl::new,
                GitLabScanResultPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of(List.of(GitLabMemberAccessLevelName.GUEST)),
                        List.of("x"),
                        true,
                        List.of(Instant.parse("2024-05-01T10:15:30Z")),
                        List.of("x"),
                        "x",
                        "x",
                        true,
                        GitLabPolicyEnforcementType.ENFORCE,
                        "x",
                        "x",
                        "x",
                        true,
                        List.of(GitLabMemberAccessLevelName.GUEST),
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of(true),
                        "x");
    }
}
