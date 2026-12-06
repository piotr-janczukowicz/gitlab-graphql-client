package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeAccess;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessTokenGranularScopeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPersonalAccessTokenScopeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"access\":\"PERSONAL_PROJECTS\"" + "," + "\"__typename\":\"AccessTokenGranularScope\"" + "}";

    private static List<Object> readWithArguments(final GitLabPersonalAccessTokenScopeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabAccessTokenGranularScopeSelector.class, GitLabAccessTokenGranularScopeSelector::access));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPersonalAccessTokenScopeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPersonalAccessTokenScopeSelectorImpl::new,
                GitLabPersonalAccessTokenScopeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabAccessTokenGranularScopeAccess.PERSONAL_PROJECTS);
    }
}
