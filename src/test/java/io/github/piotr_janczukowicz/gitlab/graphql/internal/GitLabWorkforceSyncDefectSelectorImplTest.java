package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkforceSyncDefectSubjectKind;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkforceSyncDefectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"externalXid\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"reason\":\"MISSING_IDENTIFIER\"" + ","
            + "\"relatedXid\":\"x\"" + "," + "\"rowNumber\":1" + "," + "\"subjectKind\":\"PERSON\"" + "}";

    private static List<Object> readWithArguments(final GitLabWorkforceSyncDefectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.externalXid());
        values.add(selector.id());
        values.add(selector.reason());
        values.add(selector.relatedXid());
        values.add(selector.rowNumber());
        values.add(selector.subjectKind());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkforceSyncDefectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkforceSyncDefectSelectorImpl::new,
                GitLabWorkforceSyncDefectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        GitLabWorkforceSyncDefectReason.MISSING_IDENTIFIER,
                        "x",
                        1,
                        GitLabWorkforceSyncDefectSubjectKind.PERSON);
    }
}
