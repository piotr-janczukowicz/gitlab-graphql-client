package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPushAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUnprotectAccessLevelSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBranchProtectionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowForcePush\":true" + "," + "\"codeOwnerApprovalRequired\":true"
            + "," + "\"isGroupLevel\":true" + ","
            + "\"mergeAccessLevels\":{\"nodes\": [{\"accessLevel\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"modificationBlockedByPolicy\":true" + "," + "\"protectedFromPushBySecurityPolicy\":true" + ","
            + "\"pushAccessLevels\":{\"nodes\": [{\"accessLevel\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"unprotectAccessLevels\":{\"nodes\": [{\"accessLevel\": 1}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"warnModificationBlockedByPolicy\":true" + "," + "\"warnProtectedFromPushBySecurityPolicy\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabBranchProtectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowForcePush());
        values.add(selector.codeOwnerApprovalRequired());
        values.add(selector.isGroupLevel());
        values.add(selector.mergeAccessLevels(Paging.first(1), GitLabMergeAccessLevelSelector::accessLevel));
        values.add(selector.modificationBlockedByPolicy());
        values.add(selector.protectedFromPushBySecurityPolicy());
        values.add(selector.pushAccessLevels(Paging.first(1), GitLabPushAccessLevelSelector::accessLevel));
        values.add(selector.unprotectAccessLevels(Paging.first(1), GitLabUnprotectAccessLevelSelector::accessLevel));
        values.add(selector.warnModificationBlockedByPolicy());
        values.add(selector.warnProtectedFromPushBySecurityPolicy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBranchProtectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBranchProtectionSelectorImpl::new,
                GitLabBranchProtectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        new Connection<>(List.of(1), false, null),
                        true,
                        true,
                        new Connection<>(List.of(1), false, null),
                        new Connection<>(List.of(1), false, null),
                        true,
                        true);
    }
}
