package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAdminMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserMemberRoleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"id\":\"x\"" + "," + "\"memberRole\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabUserMemberRoleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminRole(GitLabAdminMemberRoleSelector::createdAt));
        values.add(selector.id());
        values.add(selector.memberRole(GitLabMemberRoleSelector::createdAt));
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserMemberRoleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserMemberRoleSelectorImpl::new,
                GitLabUserMemberRoleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"), "x", Instant.parse("2024-05-01T10:15:30Z"), true);
    }
}
