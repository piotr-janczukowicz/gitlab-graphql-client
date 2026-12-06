package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberInterfaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMemberApprovalSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"member\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"memberRoleId\":\"x\"" + ","
            + "\"newAccessLevel\":{\"humanAccess\": \"x\"}" + "," + "\"oldAccessLevel\":{\"humanAccess\": \"x\"}" + ","
            + "\"requestedBy\":{\"active\": true}" + "," + "\"reviewedBy\":{\"active\": true}" + ","
            + "\"status\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"user\":{\"active\": true}"
            + "}";

    private static List<Object> readWithArguments(final GitLabMemberApprovalSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.member(GitLabMemberInterfaceSelector::createdAt));
        values.add(selector.memberRoleId());
        values.add(selector.newAccessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.oldAccessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.requestedBy(GitLabUserCoreSelector::active));
        values.add(selector.reviewedBy(GitLabUserCoreSelector::active));
        values.add(selector.status());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMemberApprovalSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMemberApprovalSelectorImpl::new,
                GitLabMemberApprovalSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
