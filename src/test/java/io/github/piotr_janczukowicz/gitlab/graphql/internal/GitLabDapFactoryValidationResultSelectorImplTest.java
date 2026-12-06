package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDapFactoryValidationMessageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDapFactoryValidationResultSelectorImplTest {

    private static final String RESPONSE = "{" + "\"errors\":[{\"code\": \"x\"}]" + "," + "\"valid\":true" + ","
            + "\"warnings\":[{\"code\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabDapFactoryValidationResultSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.errors(GitLabDapFactoryValidationMessageSelector::code));
        values.add(selector.valid());
        values.add(selector.warnings(GitLabDapFactoryValidationMessageSelector::code));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDapFactoryValidationResultSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDapFactoryValidationResultSelectorImpl::new,
                GitLabDapFactoryValidationResultSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), true, List.of("x"));
    }
}
