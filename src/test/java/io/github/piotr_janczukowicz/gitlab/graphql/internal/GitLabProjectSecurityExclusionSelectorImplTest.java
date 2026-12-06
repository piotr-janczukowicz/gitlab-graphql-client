package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionScannerEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExclusionTypeEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSecurityExclusionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"active\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\""
                    + "," + "\"id\":\"x\"" + "," + "\"scanner\":\"SECRET_PUSH_PROTECTION\"" + "," + "\"type\":\"PATH\""
                    + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectSecurityExclusionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.active());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.scanner());
        values.add(selector.type());
        values.add(selector.updatedAt());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectSecurityExclusionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectSecurityExclusionSelectorImpl::new,
                GitLabProjectSecurityExclusionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        GitLabExclusionScannerEnum.SECRET_PUSH_PROTECTION,
                        GitLabExclusionTypeEnum.PATH,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x");
    }
}
