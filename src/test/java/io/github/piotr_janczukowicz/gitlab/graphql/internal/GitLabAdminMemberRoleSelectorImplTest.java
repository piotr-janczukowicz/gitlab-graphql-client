package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableAdminPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabLdapAdminRoleLinkSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminMemberRoleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"description\":\"x\"" + "," + "\"detailsPath\":\"x\"" + "," + "\"editPath\":\"x\"" + ","
            + "\"enabledPermissions\":{\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"id\":\"x\"" + ","
            + "\"ldapAdminRoleLinks\":{\"nodes\": [{\"cn\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"name\":\"x\"" + "," + "\"usersCount\":1" + "}";

    private static List<Object> readWithArguments(final GitLabAdminMemberRoleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.detailsPath());
        values.add(selector.editPath());
        values.add(
                selector.enabledPermissions(Paging.first(1), GitLabCustomizableAdminPermissionSelector::description));
        values.add(selector.id());
        values.add(selector.ldapAdminRoleLinks(Paging.first(1), GitLabLdapAdminRoleLinkSelector::cn));
        values.add(selector.name());
        values.add(selector.usersCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAdminMemberRoleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAdminMemberRoleSelectorImpl::new,
                GitLabAdminMemberRoleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1);
    }
}
