package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabCiInstanceVariableSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"description\":\"x\"" + "," + "\"environmentScope\":\"x\"" + "," + "\"hidden\":true" + ","
                    + "\"id\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"masked\":true" + "," + "\"protected\":true"
                    + "," + "\"raw\":true" + "," + "\"value\":\"x\"" + "," + "\"variableType\":\"ENV_VAR\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiInstanceVariableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.environmentScope());
        values.add(selector.hidden());
        values.add(selector.id());
        values.add(selector.key());
        values.add(selector.masked());
        values.add(selector.isProtected());
        values.add(selector.raw());
        values.add(selector.value());
        values.add(selector.variableType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiInstanceVariableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiInstanceVariableSelectorImpl::new,
                GitLabCiInstanceVariableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", "x", true, "x", "x", true, true, true, "x", GitLabCiVariableType.ENV_VAR);
    }
}
