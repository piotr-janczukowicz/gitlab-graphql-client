package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleSyncStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapProviderSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLdapAdminRoleLinkSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE =
            "{" + "\"adminMemberRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + "," + "\"cn\":\"x\"" + ","
                    + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"filter\":\"x\"" + "," + "\"id\":\"x\"" + ","
                    + "\"lastSuccessfulSyncAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"provider\":{\"id\": \"x\"}" + ","
                    + "\"syncEndedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"syncError\":\"x\"" + ","
                    + "\"syncStartedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"syncStatus\":\"NEVER_SYNCED\"" + "}";

    private static List<Object> readWithArguments(final GitLabLdapAdminRoleLinkSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminMemberRole(GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.cn());
        values.add(selector.createdAt());
        values.add(selector.filter());
        values.add(selector.id());
        values.add(selector.lastSuccessfulSyncAt());
        values.add(selector.provider(GitLabLdapProviderSelector::id));
        values.add(selector.syncEndedAt());
        values.add(selector.syncError());
        values.add(selector.syncStartedAt());
        values.add(selector.syncStatus());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLdapAdminRoleLinkSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabLdapAdminRoleLinkSelectorImpl::new,
                GitLabLdapAdminRoleLinkSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        GitLabLdapAdminRoleSyncStatus.NEVER_SYNCED);
    }
}
