package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsSpecSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiInputsValue;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogResourceComponentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"includePath\":\"x\"" + "," + "\"inputs\":[{\"default\": \"text\"}]" + "," + "\"last30DayUsageCount\":1"
            + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiCatalogResourceComponentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.includePath());
        values.add(selector.inputs(GitLabCiInputsSpecSelector::defaultValue));
        values.add(selector.last30DayUsageCount());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiCatalogResourceComponentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiCatalogResourceComponentSelectorImpl::new,
                GitLabCiCatalogResourceComponentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", List.of(GitLabCiInputsValue.of("text")), 1, "x");
    }
}
