package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabStringExpressionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"field\":\"x\"" + "," + "\"operator\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabStringExpressionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.field());
        values.add(selector.operator());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabStringExpressionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabStringExpressionSelectorImpl::new,
                GitLabStringExpressionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
