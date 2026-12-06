package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldSelectOptionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomFieldType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCustomFieldSelectorImplTest {

    private static final String RESPONSE = "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"createdBy\":{\"active\": true}" + "," + "\"fieldType\":\"SINGLE_SELECT\"" + "," + "\"id\":\"x\""
            + "," + "\"name\":\"x\"" + "," + "\"selectOptions\":[{\"id\": \"x\"}]" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"updatedBy\":{\"active\": true}" + ","
            + "\"workItemTypes\":[{\"archived\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabCustomFieldSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.fieldType());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.selectOptions(GitLabCustomFieldSelectOptionSelector::id));
        values.add(selector.updatedAt());
        values.add(selector.updatedBy(GitLabUserCoreSelector::active));
        values.add(selector.workItemTypes(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCustomFieldSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCustomFieldSelectorImpl::new, GitLabCustomFieldSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        GitLabCustomFieldType.SINGLE_SELECT,
                        "x",
                        "x",
                        List.of("x"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        List.of(true));
    }
}
