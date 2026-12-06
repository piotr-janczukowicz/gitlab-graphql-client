package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessTokenGranularScopeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"access\":\"PERSONAL_PROJECTS\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"permissions\":[{\"action\": \"x\"}]" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "}";

    private static List<Object> readWithArguments(final GitLabAccessTokenGranularScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.access());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.permissions(GitLabAccessTokenPermissionSelector::action));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessTokenGranularScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAccessTokenGranularScopeSelectorImpl::new,
                GitLabAccessTokenGranularScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS, "x", "x", List.of("x"), 1.5);
    }
}
