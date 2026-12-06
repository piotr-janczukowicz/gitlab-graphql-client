package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiInputsSpecSelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE = "{" + "\"default\":\"text\"" + "," + "\"description\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"options\":\"text\"" + "," + "\"regex\":\"x\"" + "," + "\"required\":true"
            + "," + "\"rules\":[{\"default\": \"text\"}]" + "," + "\"type\":\"ARRAY\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiInputsSpecSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.defaultValue());
        values.add(selector.description());
        values.add(selector.name());
        values.add(selector.options());
        values.add(selector.regex());
        values.add(selector.required());
        values.add(selector.rules(GitLabCiInputsRuleSelector::defaultValue));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiInputsSpecSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCiInputsSpecSelectorImpl::new, GitLabCiInputsSpecSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabCiInputsValue.of(TEXT),
                        "x",
                        "x",
                        GitLabCiInputsValue.of(TEXT),
                        "x",
                        true,
                        List.of(GitLabCiInputsValue.of(TEXT)),
                        GitLabCiInputsType.ARRAY);
    }
}
