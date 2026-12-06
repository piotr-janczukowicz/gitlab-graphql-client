package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityAttributeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryEditableState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityCategoryTemplateType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityCategorySelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"editableState\":\"LOCKED\"" + ","
            + "\"id\":\"x\"" + "," + "\"multipleSelection\":true" + "," + "\"name\":\"x\"" + ","
            + "\"securityAttributes\":[{\"color\": \"x\"}]" + "," + "\"templateType\":\"BUSINESS_IMPACT\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityCategorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.editableState());
        values.add(selector.id());
        values.add(selector.multipleSelection());
        values.add(selector.name());
        values.add(selector.securityAttributes(GitLabSecurityAttributeSelector::color));
        values.add(selector.templateType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityCategorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityCategorySelectorImpl::new,
                GitLabSecurityCategorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabSecurityCategoryEditableState.LOCKED,
                        "x",
                        true,
                        "x",
                        List.of("x"),
                        GitLabSecurityCategoryTemplateType.BUSINESS_IMPACT);
    }
}
