package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryReferrerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryTagPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRepositoryTagSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"digest\":\"x\""
            + "," + "\"location\":\"x\"" + "," + "\"mediaType\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"path\":\"x\""
            + "," + "\"protection\":{\"immutable\": true}" + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"referrers\":[{\"artifactType\": \"x\"}]" + "," + "\"revision\":\"x\"" + "," + "\"shortRevision\":\"x\""
            + "," + "\"totalSize\":\"1\"" + "," + "\"userPermissions\":{\"destroyContainerRepositoryTag\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryTagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.digest());
        values.add(selector.location());
        values.add(selector.mediaType());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.protection(GitLabContainerProtectionAccessLevelSelector::immutable));
        values.add(selector.publishedAt());
        values.add(selector.referrers(GitLabContainerRepositoryReferrerSelector::artifactType));
        values.add(selector.revision());
        values.add(selector.shortRevision());
        values.add(selector.totalSize());
        values.add(selector.userPermissions(
                GitLabContainerRepositoryTagPermissionsSelector::destroyContainerRepositoryTag));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryTagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryTagSelectorImpl::new,
                GitLabContainerRepositoryTagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        List.of("x"),
                        "x",
                        "x",
                        BigInteger.ONE,
                        true);
    }
}
