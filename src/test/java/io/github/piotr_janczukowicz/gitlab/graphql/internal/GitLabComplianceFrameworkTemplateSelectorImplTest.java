package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceFrameworkTemplateSelectorImplTest {

    private static final String RESPONSE = "{" + "\"color\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"json\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"templateVersion\":1" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceFrameworkTemplateSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.json());
        values.add(selector.name());
        values.add(selector.templateVersion());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceFrameworkTemplateSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceFrameworkTemplateSelectorImpl::new,
                GitLabComplianceFrameworkTemplateSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", 1);
    }
}
