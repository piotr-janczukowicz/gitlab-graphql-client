package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegment;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAlertManagementPayloadAlertMappingFieldSelectorImplTest {

    private static final String RESPONSE = "{" + "\"fieldName\":\"TITLE\"" + "," + "\"label\":\"x\"" + ","
            + "\"path\":[\"text\"]" + "," + "\"type\":\"ARRAY\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fieldName());
        values.add(selector.label());
        values.add(selector.path());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementPayloadAlertMappingFieldSelectorImpl::new,
                GitLabAlertManagementPayloadAlertMappingFieldSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabAlertManagementPayloadAlertFieldName.TITLE,
                        "x",
                        List.of(GitLabPayloadAlertFieldPathSegment.of("text")),
                        GitLabAlertManagementPayloadAlertFieldType.ARRAY);
    }
}
