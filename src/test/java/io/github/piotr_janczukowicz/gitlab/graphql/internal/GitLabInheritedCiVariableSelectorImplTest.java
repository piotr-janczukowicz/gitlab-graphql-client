package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiVariableType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInheritedCiVariableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"environmentScope\":\"x\"" + ","
            + "\"groupCiCdSettingsPath\":\"x\"" + "," + "\"groupName\":\"x\"" + "," + "\"hidden\":true" + ","
            + "\"id\":\"x\"" + "," + "\"key\":\"x\"" + "," + "\"masked\":true" + "," + "\"protected\":true" + ","
            + "\"raw\":true" + "," + "\"variableType\":\"ENV_VAR\"" + "}";

    private static List<Object> readWithArguments(final GitLabInheritedCiVariableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.environmentScope());
        values.add(selector.groupCiCdSettingsPath());
        values.add(selector.groupName());
        values.add(selector.hidden());
        values.add(selector.id());
        values.add(selector.key());
        values.add(selector.masked());
        values.add(selector.isProtected());
        values.add(selector.raw());
        values.add(selector.variableType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabInheritedCiVariableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabInheritedCiVariableSelectorImpl::new,
                GitLabInheritedCiVariableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", "x", "x", "x", true, "x", "x", true, true, true, GitLabCiVariableType.ENV_VAR);
    }
}
