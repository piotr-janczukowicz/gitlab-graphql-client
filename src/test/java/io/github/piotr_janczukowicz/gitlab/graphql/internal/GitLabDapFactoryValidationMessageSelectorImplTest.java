package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryValidationMessageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"code\":\"x\"" + "," + "\"message\":\"x\"" + "," + "\"path\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryValidationMessageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.code());
        values.add(selector.message());
        values.add(selector.path());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryValidationMessageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryValidationMessageSelectorImpl::new,
                GitLabDapFactoryValidationMessageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
