package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecretsManagementAction;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecretsPermissionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"actions\":[\"READ\"]" + "," + "\"expiredAt\":\"2024-05-01\"" + ","
            + "\"grantedBy\":{\"active\": true}" + "," + "\"principal\":{\"id\": \"x\"}" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSecretsPermissionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actions());
        values.add(selector.expiredAt());
        values.add(selector.grantedBy(GitLabUserCoreSelector::active));
        values.add(selector.principal(GitLabPrincipalSelector::id));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecretsPermissionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecretsPermissionSelectorImpl::new,
                GitLabProjectSecretsPermissionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(List.of(GitLabSecretsManagementAction.READ), LocalDate.of(2024, 5, 1), true, "x", 1.5);
    }
}
