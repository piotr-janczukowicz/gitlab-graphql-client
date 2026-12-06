package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRepositoryCodeownerErrorSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositoryCodeownerValidationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"total\":1" + "," + "\"validationErrors\":[{\"code\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabRepositoryCodeownerValidationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.total());
        values.add(selector.validationErrors(GitLabRepositoryCodeownerErrorSelector::code));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositoryCodeownerValidationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositoryCodeownerValidationSelectorImpl::new,
                GitLabRepositoryCodeownerValidationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, List.of("x"));
    }
}
