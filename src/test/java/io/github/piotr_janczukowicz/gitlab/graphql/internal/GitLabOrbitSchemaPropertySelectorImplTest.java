package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSchemaPropertySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"dataType\":\"x\"" + "," + "\"defaultColumn\":true" + "," + "\"enumValues\":[\"x\"]" + ","
                    + "\"name\":\"x\"" + "," + "\"nullable\":true" + "," + "\"textSearchable\":true" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSchemaPropertySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.dataType());
        values.add(selector.defaultColumn());
        values.add(selector.enumValues());
        values.add(selector.name());
        values.add(selector.nullable());
        values.add(selector.textSearchable());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSchemaPropertySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitSchemaPropertySelectorImpl::new,
                GitLabOrbitSchemaPropertySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, List.of("x"), "x", true, true);
    }
}
