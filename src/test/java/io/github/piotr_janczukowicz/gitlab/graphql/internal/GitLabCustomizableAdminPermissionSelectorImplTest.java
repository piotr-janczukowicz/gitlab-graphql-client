package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleAdminPermission;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomizableAdminPermissionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"requirements\":[\"READ_ADMIN_CICD\"]" + "," + "\"value\":\"READ_ADMIN_CICD\"" + "}";

    private static List<Object> readWithArguments(final GitLabCustomizableAdminPermissionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.name());
        values.add(selector.requirements());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomizableAdminPermissionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCustomizableAdminPermissionSelectorImpl::new,
                GitLabCustomizableAdminPermissionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        List.of(GitLabMemberRoleAdminPermission.READ_ADMIN_CICD),
                        GitLabMemberRoleAdminPermission.READ_ADMIN_CICD);
    }
}
