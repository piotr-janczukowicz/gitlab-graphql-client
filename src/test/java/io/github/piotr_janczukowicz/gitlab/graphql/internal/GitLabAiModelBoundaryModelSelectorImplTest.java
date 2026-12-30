package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryModelStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryModelSelectorImplTest {

    private static final String RESPONSE = "{" + "\"baseModel\":\"x\"" + "," + "\"cost\":\"x\"" + ","
            + "\"developer\":\"x\"" + "," + "\"developerCountry\":\"x\"" + "," + "\"family\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"providers\":[\"x\"]" + "," + "\"rule\":\"x\"" + "," + "\"setBy\":\"x\"" + ","
            + "\"status\":\"ALLOWED\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundaryModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseModel());
        values.add(selector.cost());
        values.add(selector.developer());
        values.add(selector.developerCountry());
        values.add(selector.family());
        values.add(selector.name());
        values.add(selector.providers());
        values.add(selector.rule());
        values.add(selector.setBy());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundaryModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundaryModelSelectorImpl::new,
                GitLabAiModelBoundaryModelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", "x", "x", "x", "x", List.of("x"), "x", "x", GitLabAiModelBoundaryModelStatus.ALLOWED);
    }
}
