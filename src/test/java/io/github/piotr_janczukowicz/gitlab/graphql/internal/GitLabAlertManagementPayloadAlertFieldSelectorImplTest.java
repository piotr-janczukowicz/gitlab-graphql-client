package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAlertManagementPayloadAlertFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPayloadAlertFieldPathSegment;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAlertManagementPayloadAlertFieldSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"label\":\"x\"" + "," + "\"path\":[\"text\"]" + "," + "\"type\":\"ARRAY\"" + "}";

    private static List<Object> readWithArguments(final GitLabAlertManagementPayloadAlertFieldSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.label());
        values.add(selector.path());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAlertManagementPayloadAlertFieldSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAlertManagementPayloadAlertFieldSelectorImpl::new,
                GitLabAlertManagementPayloadAlertFieldSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of(GitLabPayloadAlertFieldPathSegment.of("text")),
                        GitLabAlertManagementPayloadAlertFieldType.ARRAY);
    }
}
