package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiAdditionalContextCategory;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiAdditionalContextSelectorImplTest {

    private static final String RESPONSE = "{" + "\"category\":\"FILE\"" + "," + "\"content\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"metadata\":\"text\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiAdditionalContextSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.category());
        values.add(selector.content());
        values.add(selector.id());
        values.add(selector.metadata());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiAdditionalContextSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiAdditionalContextSelectorImpl::new,
                GitLabAiAdditionalContextSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabAiAdditionalContextCategory.FILE, "x", "x", GitLabJson.of("text"));
    }
}
