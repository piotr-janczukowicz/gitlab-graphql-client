package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiJobTokenScopeTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"avatarUrl\":\"x\"" + "," + "\"__typename\":\"CiJobTokenAccessibleGroup\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiJobTokenScopeTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabCiJobTokenAccessibleGroupSelector.class, GitLabCiJobTokenAccessibleGroupSelector::avatarUrl));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiJobTokenScopeTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiJobTokenScopeTargetSelectorImpl::new,
                GitLabCiJobTokenScopeTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
