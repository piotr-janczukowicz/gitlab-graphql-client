package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityAttributeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"color\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"editableState\":\"LOCKED\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"securityCategory\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityAttributeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.description());
        values.add(selector.editableState());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.securityCategory(GitLabSecurityCategorySelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityAttributeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityAttributeSelectorImpl::new,
                GitLabSecurityAttributeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", GitLabSecurityCategoryEditableState.LOCKED, "x", "x", "x");
    }
}
