package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositoryCodeownerErrorSelectorImplTest {

    private static final String RESPONSE = "{" + "\"code\":\"x\"" + "," + "\"lines\":[1]" + "}";

    private static List<Object> readWithArguments(final GitLabRepositoryCodeownerErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.code());
        values.add(selector.lines());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositoryCodeownerErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositoryCodeownerErrorSelectorImpl::new,
                GitLabRepositoryCodeownerErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1));
    }
}
