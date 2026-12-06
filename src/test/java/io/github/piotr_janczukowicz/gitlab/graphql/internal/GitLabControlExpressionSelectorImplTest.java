package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBooleanExpressionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabControlExpressionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"expression\":{\"__typename\": \"BooleanExpression\", \"field\": \"x\"}" + "," + "\"id\":\"x\""
                    + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabControlExpressionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.expression(
                child -> child.on(GitLabBooleanExpressionSelector.class, GitLabBooleanExpressionSelector::field)));
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabControlExpressionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabControlExpressionSelectorImpl::new,
                GitLabControlExpressionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
